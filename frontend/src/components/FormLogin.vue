<template>

  <form @submit="OnSubmit">

    <Card>

      <CardHeader>
        <CardTitle>เข้าสู่ระบบ</CardTitle>
        <CardDescription>กรอกข้อมูลเพื่อเข้าสู่ระบบ</CardDescription>
      </CardHeader>

      <CardContent class="flex flex-col gap-5">

        <FormField v-slot="{ componentField }" name="email">
          <FormItem>
            <FormLabel>อีเมลล์</FormLabel>
            <FormControl>
              <Input type="email" placeholder="กรอกอีเมลล์" v-bind="componentField" />
            </FormControl>
            <FormMessage />
          </FormItem>
        </FormField>

        <FormField v-slot="{ componentField }" name="password">
          <FormItem>
            <FormLabel>รหัสผ่าน</FormLabel>
            <FormControl>
              <Input type="password" placeholder="กรอกรหัสผ่าน" v-bind="componentField" />
            </FormControl>
            <FormMessage />
          </FormItem>
        </FormField>

      </CardContent>

      <CardFooter>
        <Button class="w-full" type="submit" variant="default">
          เข้าสู่ระบบ
        </Button>
      </CardFooter>

    </Card>

  </form>

</template>

<script lang="ts" setup>

import {
  Card,
  CardContent,
  CardDescription,
  CardFooter,
  CardHeader,
  CardTitle,
} from '@/components/ui/card'
import { Button } from "@/components/ui/button"
import {
  FormControl,
  FormField,
  FormItem,
  FormLabel,
  FormMessage,
} from "@/components/ui/form"

import Input from './ui/input/Input.vue';
import { toTypedSchema } from '@vee-validate/zod';
import { useForm } from 'vee-validate';
import z from "zod/v4";
import type { LoginForm } from "@/types/interface";


const formSchema = toTypedSchema(

  z.object({

    email: z.string()
      .email({ message: "กรุณากรอกอีเมลที่ถูกต้อง" })
      .regex(z.regexes.html5Email, { message: "รูปแบบอีเมลไม่ถูกต้อง" }),

    password: z.string()
      .min(1, { message: "กรุณากรอกรหัสผ่าน" })
      .max(100, { message: "รหัสผ่านต้องไม่เกิน 100 ตัวอักษร" }),

  })

);

const { handleSubmit } = useForm({
  validationSchema: formSchema,
  initialValues: {
    email: "",
    password: ""
  }
})

const OnSubmit = handleSubmit((values: LoginForm) => {
  console.log('email : ', values.email)
  console.log('password : ', values.password)
  console.log('json : ', values)
})

</script>

<style scoped></style>